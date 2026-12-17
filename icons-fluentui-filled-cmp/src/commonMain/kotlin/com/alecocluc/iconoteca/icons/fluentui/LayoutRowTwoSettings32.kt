package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwoSettings32: ImageVector
    get() {
        if (_LayoutRowTwoSettings32 != null) {
            return _LayoutRowTwoSettings32!!
        }
        _LayoutRowTwoSettings32 = ImageVector.Builder(
            name = "LayoutRowTwoSettings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(17.53f)
                arcToRelative(8.99f, 8.99f, 0f, false, true, 5.94f, 0f)
                horizontalLineTo(29f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(3f, 17f)
                horizontalLineToRelative(14.27f)
                arcToRelative(8.97f, 8.97f, 0f, false, false, -0.9f, 12f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(17f)
                close()
                moveToRelative(15.84f, 2.54f)
                curveToRelative(0.26f, 0.84f, -0.25f, 1.73f, -1.11f, 1.92f)
                lineToRelative(-1.54f, 0.35f)
                arcToRelative(7.52f, 7.52f, 0f, false, false, -0.04f, 3.2f)
                lineToRelative(1.7f, 0.42f)
                curveToRelative(0.83f, 0.2f, 1.33f, 1.06f, 1.1f, 1.89f)
                lineToRelative(-0.5f, 1.72f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 2.75f, 1.6f)
                lineToRelative(1.26f, -1.3f)
                curveToRelative(0.6f, -0.62f, 1.6f, -0.62f, 2.2f, 0f)
                lineToRelative(1.23f, 1.27f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 2.73f, -1.63f)
                lineToRelative(-0.46f, -1.52f)
                arcToRelative(1.52f, 1.52f, 0f, false, true, 1.11f, -1.92f)
                lineToRelative(1.54f, -0.36f)
                arcToRelative(7.52f, 7.52f, 0f, false, false, 0.04f, -3.18f)
                lineToRelative(-1.7f, -0.43f)
                arcToRelative(1.52f, 1.52f, 0f, false, true, -1.1f, -1.89f)
                lineToRelative(0.5f, -1.72f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2.75f, -1.6f)
                lineToRelative(-1.26f, 1.3f)
                curveToRelative(-0.6f, 0.62f, -1.6f, 0.62f, -2.2f, 0f)
                lineToRelative(-1.23f, -1.27f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2.73f, 1.63f)
                lineToRelative(0.46f, 1.52f)
                close()
                moveToRelative(6.66f, 3.96f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _LayoutRowTwoSettings32!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwoSettings32: ImageVector? = null
