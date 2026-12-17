package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DualScreenArrowRight24: ImageVector
    get() {
        if (_DualScreenArrowRight24 != null) {
            return _DualScreenArrowRight24!!
        }
        _DualScreenArrowRight24 = ImageVector.Builder(
            name = "DualScreenArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 9.97f)
                verticalLineToRelative(10.28f)
                curveToRelative(0f, 0.97f, -0.79f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(13f)
                curveToRelative(-0.09f, 0f, -0.17f, 0f, -0.26f, -0.02f)
                verticalLineTo(11.8f)
                arcTo(6.47f, 6.47f, 0f, false, false, 22f, 9.97f)
                close()
                moveTo(10.02f, 6f)
                arcToRelative(6.63f, 6.63f, 0f, false, false, 1.22f, 4.32f)
                verticalLineToRelative(11.66f)
                lineTo(11f, 22f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 22f, 2f, 21.2f, 2f, 20.25f)
                verticalLineTo(7.75f)
                curveTo(2f, 6.78f, 2.78f, 6f, 3.75f, 6f)
                horizontalLineToRelative(6.27f)
                close()
                moveToRelative(-0.78f, 11.5f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-1.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(16.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.1f)
                close()
                moveTo(16.5f, 1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0.3f, 2.55f)
                lineToRelative(-0.08f, 0.04f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.56f)
                lineToRelative(0.06f, 0.07f)
                lineTo(18.29f, 6f)
                horizontalLineTo(13.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(0.18f)
                curveToRelative(0.04f, 0.2f, 0.2f, 0.36f, 0.4f, 0.4f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(2.53f, -2.53f)
                lineToRelative(0.04f, -0.05f)
                lineToRelative(0.04f, -0.08f)
                lineToRelative(0.03f, -0.08f)
                verticalLineTo(6.39f)
                lineToRelative(-0.03f, -0.08f)
                lineToRelative(-0.04f, -0.08f)
                lineToRelative(-0.04f, -0.05f)
                lineToRelative(-2.53f, -2.53f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, -0.04f)
                close()
            }
        }.build()
        return _DualScreenArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenArrowRight24: ImageVector? = null
