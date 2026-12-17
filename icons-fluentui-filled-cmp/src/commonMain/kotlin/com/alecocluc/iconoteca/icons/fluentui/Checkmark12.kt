package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkmark12: ImageVector
    get() {
        if (_Checkmark12 != null) {
            return _Checkmark12!!
        }
        _Checkmark12 = ImageVector.Builder(
            name = "Checkmark12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.76f, 3.2f)
                curveToRelative(0.3f, 0.29f, 0.32f, 0.76f, 0.04f, 1.06f)
                lineToRelative(-4.25f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.08f, 0.02f)
                lineTo(2.22f, 6.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(1.7f, 1.7f)
                lineTo(8.7f, 3.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -0.04f)
                close()
            }
        }.build()
        return _Checkmark12!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark12: ImageVector? = null
