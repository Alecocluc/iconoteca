package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AutoFixOff: ImageVector
    get() {
        if (_AutoFixOff != null) {
            return _AutoFixOff!!
        }
        _AutoFixOff = ImageVector.Builder(
            name = "AutoFixOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23f, 1f)
                lineToRelative(-2.5f, 1.4f)
                lineTo(18f, 1f)
                lineToRelative(1.4f, 2.5f)
                lineTo(18f, 6f)
                lineToRelative(2.5f, -1.4f)
                lineTo(23f, 6f)
                lineToRelative(-1.4f, -2.5f)
                lineTo(23f, 1f)
                close()
                moveToRelative(-8.34f, 6.22f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(-2.44f, 2.44f)
                lineToRelative(0.81f, 0.81f)
                lineToRelative(2.55f, -2.55f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.34f, -2.34f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(11.4f, 8.84f)
                lineToRelative(0.81f, 0.81f)
                lineToRelative(2.45f, -2.43f)
                close()
                moveToRelative(-0.78f, 6.65f)
                lineToRelative(-3.75f, -3.75f)
                lineToRelative(-6.86f, -6.86f)
                lineTo(2f, 4.53f)
                lineToRelative(6.86f, 6.86f)
                lineToRelative(-6.57f, 6.57f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.34f, 2.34f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(6.57f, -6.57f)
                lineTo(19.47f, 22f)
                lineToRelative(1.27f, -1.27f)
                lineToRelative(-6.86f, -6.86f)
                close()
            }
        }.build()
        return _AutoFixOff!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFixOff: ImageVector? = null
