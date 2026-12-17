package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Airplane16: ImageVector
    get() {
        if (_Airplane16 != null) {
            return _Airplane16!!
        }
        _Airplane16 = ImageVector.Builder(
            name = "Airplane16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.9f, 1f)
                arcTo(0.9f, 0.9f, 0f, false, false, 7f, 2.05f)
                lineToRelative(0.69f, 4.43f)
                lineToRelative(-1.88f, 0.17f)
                lineTo(4.57f, 4.5f)
                arcTo(0.96f, 0.96f, 0f, false, false, 3.73f, 4f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.33f, -0.73f, 0.73f)
                verticalLineToRelative(2.18f)
                lineTo(1.97f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                lineTo(3f, 9.1f)
                verticalLineToRelative(2.17f)
                curveToRelative(0f, 0.4f, 0.33f, 0.73f, 0.73f, 0.73f)
                curveToRelative(0.35f, 0f, 0.67f, -0.19f, 0.84f, -0.49f)
                lineTo(5.8f, 9.35f)
                lineToRelative(1.88f, 0.17f)
                lineToRelative(-0.68f, 4.43f)
                arcTo(0.9f, 0.9f, 0f, false, false, 7.9f, 15f)
                curveToRelative(0.51f, 0f, 0.98f, -0.3f, 1.2f, -0.77f)
                lineToRelative(2.02f, -4.4f)
                curveToRelative(0.62f, 0.06f, 1.25f, 0.17f, 1.87f, 0.17f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                curveToRelative(-0.62f, 0f, -1.25f, 0.11f, -1.87f, 0.17f)
                lineTo(9.1f, 1.77f)
                arcTo(1.32f, 1.32f, 0f, false, false, 7.9f, 1f)
                close()
            }
        }.build()
        return _Airplane16!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane16: ImageVector? = null
