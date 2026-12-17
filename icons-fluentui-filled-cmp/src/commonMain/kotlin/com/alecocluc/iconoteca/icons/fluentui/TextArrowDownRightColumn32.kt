package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextArrowDownRightColumn32: ImageVector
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
                moveTo(2f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(16f, -0.75f)
                curveTo(18f, 6.45f, 19.46f, 5f, 21.25f, 5f)
                horizontalLineToRelative(4.5f)
                curveTo(27.55f, 5f, 29f, 6.46f, 29f, 8.25f)
                verticalLineTo(13f)
                horizontalLineTo(18f)
                verticalLineTo(8.25f)
                close()
                moveTo(29f, 15f)
                horizontalLineTo(18f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(0f, 7f)
                horizontalLineTo(18f)
                verticalLineToRelative(4.75f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(22f)
                close()
                moveTo(5f, 14f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(3.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(4.09f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineToRelative(4f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(2.3f, 2.3f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 17.5f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _TextArrowDownRightColumn32!!
    }

@Suppress("ObjectPropertyName")
private var _TextArrowDownRightColumn32: ImageVector? = null
