package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ForkLeft: ImageVector
    get() {
        if (_ForkLeft != null) {
            return _ForkLeft!!
        }
        _ForkLeft = ImageVector.Builder(
            name = "ForkLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 20f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(-0.73f, -2.58f, -3.07f, -3.47f, -5.17f, -3f)
                lineToRelative(0.88f, 0.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineTo(4.71f, 13.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineTo(7.3f, 9.7f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineToRelative(-0.88f, 0.89f)
                curveToRelative(1.51f, -0.33f, 3.73f, 0.08f, 5.17f, 1.36f)
                verticalLineTo(6.83f)
                lineToRelative(-0.88f, 0.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineToRelative(2.59f, -2.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineTo(17.3f, 6.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineTo(15f, 6.83f)
                verticalLineTo(20f)
                close()
            }
        }.build()
        return _ForkLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ForkLeft: ImageVector? = null
