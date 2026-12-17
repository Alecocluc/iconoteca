package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GavelProhibited16: ImageVector
    get() {
        if (_GavelProhibited16 != null) {
            return _GavelProhibited16!!
        }
        _GavelProhibited16 = ImageVector.Builder(
            name = "GavelProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.24f, 2.23f)
                lineToRelative(0.3f, 0.46f)
                lineToRelative(-2.79f, 2.79f)
                lineToRelative(-0.46f, -0.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.08f, -0.77f)
                lineToRelative(2.26f, -2.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.77f, 0.08f)
                close()
                moveToRelative(-0.02f, 4.85f)
                lineTo(6.61f, 6.04f)
                lineTo(9.1f, 3.55f)
                lineToRelative(1.12f, 1.73f)
                curveToRelative(0.12f, 0.18f, 0.27f, 0.33f, 0.45f, 0.45f)
                lineToRelative(0.44f, 0.28f)
                arcToRelative(5.58f, 5.58f, 0f, false, true, 2.39f, 0.36f)
                lineTo(11.2f, 4.9f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.15f, -0.15f)
                lineTo(9.08f, 1.69f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.32f, -0.25f)
                lineTo(4.5f, 3.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.25f, 2.32f)
                lineToRelative(1.42f, 0.92f)
                lineToRelative(-4.58f, 4.59f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 2.83f)
                lineToRelative(1.7f, -1.7f)
                arcTo(5.52f, 5.52f, 0f, false, true, 6f, 11.35f)
                lineToRelative(-2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.41f, -1.41f)
                lineToRelative(4.74f, -4.73f)
                lineToRelative(0.42f, 0.27f)
                lineToRelative(0.77f, -0.7f)
                close()
                moveTo(7f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.6f, -2.8f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.7f, -2.1f)
                close()
                moveToRelative(3.5f, 3.5f)
                curveToRelative(-0.79f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.8f, 5.6f)
                close()
            }
        }.build()
        return _GavelProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _GavelProhibited16: ImageVector? = null
