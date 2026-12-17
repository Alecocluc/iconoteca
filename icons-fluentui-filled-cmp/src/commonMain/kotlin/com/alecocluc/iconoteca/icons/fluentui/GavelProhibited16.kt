package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GavelProhibited16: ImageVector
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
                moveTo(6.77f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.32f, 0.25f)
                lineToRelative(0.18f, 0.28f)
                lineToRelative(-4.24f, 4.24f)
                lineToRelative(-0.28f, -0.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.25f, -2.32f)
                lineTo(6.77f, 1.5f)
                close()
                moveToRelative(-0.88f, 5.32f)
                lineTo(9.82f, 2.9f)
                lineToRelative(1.23f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.16f)
                lineToRelative(1.91f, 1.23f)
                lineToRelative(-0.04f, 0.05f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.42f, 7.8f)
                lineTo(5.9f, 6.82f)
                close()
                moveTo(6f, 11.5f)
                curveToRelative(0f, -1.06f, 0.3f, -2.05f, 0.82f, -2.89f)
                lineToRelative(-0.94f, -0.6f)
                lineToRelative(-4.44f, 4.43f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.12f, 2.12f)
                lineToRelative(2.47f, -2.47f)
                curveToRelative(-0.02f, -0.2f, -0.03f, -0.39f, -0.03f, -0.59f)
                close()
                moveToRelative(1f, 0f)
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
