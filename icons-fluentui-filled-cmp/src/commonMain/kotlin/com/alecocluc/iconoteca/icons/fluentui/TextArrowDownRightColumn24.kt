package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextArrowDownRightColumn24: ImageVector
    get() {
        if (_TextArrowDownRightColumn24 != null) {
            return _TextArrowDownRightColumn24!!
        }
        _TextArrowDownRightColumn24 = ImageVector.Builder(
            name = "TextArrowDownRightColumn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(0f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(13f, 6.25f)
                curveTo(13f, 5.01f, 14f, 4f, 15.25f, 4f)
                horizontalLineToRelative(3.5f)
                curveTo(19.99f, 4f, 21f, 5f, 21f, 6.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-8f)
                verticalLineTo(6.25f)
                close()
                moveTo(13f, 11f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(8f, 5.5f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(16.5f)
                close()
                moveTo(3.75f, 10f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-1.22f, -1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1.22f, -1.22f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 13.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextArrowDownRightColumn24!!
    }

@Suppress("ObjectPropertyName")
private var _TextArrowDownRightColumn24: ImageVector? = null
