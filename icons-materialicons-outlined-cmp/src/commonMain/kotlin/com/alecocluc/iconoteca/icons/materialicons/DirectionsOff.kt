package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DirectionsOff: ImageVector
    get() {
        if (_DirectionsOff != null) {
            return _DirectionsOff!!
        }
        _DirectionsOff = ImageVector.Builder(
            name = "DirectionsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.71f, 11.29f)
                lineToRelative(-9f, -9f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.21f, 5.38f)
                lineToRelative(1.41f, 1.41f)
                lineTo(12f, 4.42f)
                lineTo(19.58f, 12f)
                lineToRelative(-2.38f, 2.38f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(3.09f, -3.09f)
                curveToRelative(0.4f, -0.37f, 0.4f, -1f, 0.01f, -1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 7.5f)
                verticalLineToRelative(2.67f)
                lineToRelative(2.17f, 2.17f)
                lineTo(16.5f, 11f)
                close()
                moveTo(1.39f, 4.22f)
                lineToRelative(3.99f, 3.99f)
                lineToRelative(-3.09f, 3.09f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(9f, 9f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(3.09f, -3.09f)
                lineToRelative(3.99f, 3.99f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                close()
                moveToRelative(6.64f, 6.63f)
                curveToRelative(-0.01f, 0.05f, -0.04f, 0.1f, -0.04f, 0.15f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.18f)
                lineToRelative(4.38f, 4.38f)
                lineTo(12f, 19.58f)
                lineTo(4.42f, 12f)
                lineTo(6.8f, 9.62f)
                lineToRelative(1.23f, 1.23f)
                close()
            }
        }.build()
        return _DirectionsOff!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsOff: ImageVector? = null
