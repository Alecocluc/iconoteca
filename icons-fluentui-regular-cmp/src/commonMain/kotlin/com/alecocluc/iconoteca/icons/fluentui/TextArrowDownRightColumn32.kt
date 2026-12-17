package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextArrowDownRightColumn32: ImageVector
    get() {
        if (_TextArrowDownRightColumn32 != null) {
            return _TextArrowDownRightColumn32!!
        }
        _TextArrowDownRightColumn32 = ImageVector.Builder(
            name = "TextArrowDownRightColumn32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(18.25f, -3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 18f, 8.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(8.25f)
                curveTo(29f, 6.45f, 27.54f, 5f, 25.75f, 5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(27f, 13f)
                horizontalLineToRelative(-7f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(13f)
                close()
                moveToRelative(-7f, 2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(0f, 7f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(22f)
                close()
                moveTo(4f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 20f)
                horizontalLineToRelative(4.09f)
                lineToRelative(-2.3f, -2.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.4f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-4f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.4f)
                lineToRelative(2.3f, -2.3f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 17.5f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _TextArrowDownRightColumn32!!
    }

@Suppress("ObjectPropertyName")
private var _TextArrowDownRightColumn32: ImageVector? = null
