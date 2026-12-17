package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Prohibited12: ImageVector
    get() {
        if (_Prohibited12 != null) {
            return _Prohibited12!!
        }
        _Prohibited12 = ImageVector.Builder(
            name = "Prohibited12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6f)
                arcTo(5f, 5f, 0f, true, true, 1f, 6f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
                moveTo(9.5f, 6f)
                curveToRelative(0f, -0.7f, -0.2f, -1.34f, -0.55f, -1.89f)
                lineTo(4.1f, 8.95f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9.5f, 6f)
                close()
                moveTo(7.89f, 3.05f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3.05f, 7.9f)
                lineTo(7.9f, 3.05f)
                close()
            }
        }.build()
        return _Prohibited12!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited12: ImageVector? = null
