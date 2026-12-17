package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.StarArrowRight32: ImageVector
    get() {
        if (_StarArrowRight32 != null) {
            return _StarArrowRight32!!
        }
        _StarArrowRight32 = ImageVector.Builder(
            name = "StarArrowRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.4f, 11.35f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, -0.55f)
                lineToRelative(-3.2f, -6.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-3.2f, 6.52f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, 0.55f)
                lineTo(4.43f, 12.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.28f, 0.85f)
                lineToRelative(1.26f, 1.23f)
                arcToRelative(9f, 9f, 0f, false, false, -0.9f, 0.53f)
                lineToRelative(-1.06f, -1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.83f, -2.55f)
                lineToRelative(7.18f, -1.05f)
                lineToRelative(3.2f, -6.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.69f, 0f)
                lineToRelative(3.2f, 6.52f)
                lineToRelative(7.17f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.83f, 2.55f)
                lineToRelative(-5.2f, 5.1f)
                lineToRelative(1.23f, 7.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.18f, 1.58f)
                lineTo(18f, 25.5f)
                curveToRelative(0.1f, -0.32f, 0.2f, -0.65f, 0.27f, -0.98f)
                lineToRelative(4.6f, 2.43f)
                curveToRelative(0.36f, 0.2f, 0.8f, -0.12f, 0.72f, -0.53f)
                lineToRelative(-1.22f, -7.18f)
                arcToRelative(1f, 1f, 0f, false, true, 0.29f, -0.88f)
                lineToRelative(5.2f, -5.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.29f, -0.85f)
                lineToRelative(-7.17f, -1.05f)
                close()
                moveTo(17f, 22.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 15f, 0f)
                close()
                moveToRelative(-12.25f, -1f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(4f, 4f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(12.44f, 23f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _StarArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _StarArrowRight32: ImageVector? = null
