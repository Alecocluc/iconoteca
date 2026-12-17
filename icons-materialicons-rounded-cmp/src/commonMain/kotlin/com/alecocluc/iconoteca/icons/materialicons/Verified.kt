package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Verified: ImageVector
    get() {
        if (_Verified != null) {
            return _Verified!!
        }
        _Verified = ImageVector.Builder(
            name = "Verified",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23f, 12f)
                lineToRelative(-2.44f, -2.79f)
                lineToRelative(0.34f, -3.69f)
                lineToRelative(-3.61f, -0.82f)
                lineToRelative(-1.89f, -3.2f)
                lineTo(12f, 2.96f)
                lineTo(8.6f, 1.5f)
                lineTo(6.71f, 4.69f)
                lineTo(3.1f, 5.5f)
                lineToRelative(0.34f, 3.7f)
                lineTo(1f, 12f)
                lineToRelative(2.44f, 2.79f)
                lineToRelative(-0.34f, 3.7f)
                lineToRelative(3.61f, 0.82f)
                lineTo(8.6f, 22.5f)
                lineToRelative(3.4f, -1.47f)
                lineToRelative(3.4f, 1.46f)
                lineToRelative(1.89f, -3.19f)
                lineToRelative(3.61f, -0.82f)
                lineToRelative(-0.34f, -3.69f)
                lineTo(23f, 12f)
                close()
                moveTo(9.38f, 16.01f)
                lineTo(7f, 13.61f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineToRelative(0.07f, -0.07f)
                curveToRelative(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0f)
                lineToRelative(1.61f, 1.62f)
                lineToRelative(5.15f, -5.16f)
                curveToRelative(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0f)
                lineToRelative(0.07f, 0.07f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineToRelative(-5.92f, 5.94f)
                curveToRelative(-0.41f, 0.39f, -1.04f, 0.39f, -1.44f, 0f)
                close()
            }
        }.build()
        return _Verified!!
    }

@Suppress("ObjectPropertyName")
private var _Verified: ImageVector? = null
