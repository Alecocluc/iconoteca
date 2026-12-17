package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Trello: ImageVector
    get() {
        if (_Trello != null) {
            return _Trello!!
        }
        _Trello = ImageVector.Builder(
            name = "Trello",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(392.3f, 32f)
                lineTo(56.1f, 32f)
                curveToRelative(-31f, 0f, -56.1f, 25.1f, -56.1f, 56f)
                curveToRelative(-0.1f, 0f, 0f, -4f, 0f, 336f)
                curveToRelative(0f, 30.9f, 25.1f, 56f, 56f, 56f)
                lineToRelative(336.2f, 0f)
                curveToRelative(30.8f, -0.2f, 55.7f, -25.2f, 55.7f, -56f)
                lineToRelative(0f, -336f)
                curveToRelative(0.1f, -30.8f, -24.8f, -55.8f, -55.6f, -56f)
                close()
                moveTo(197f, 371.3f)
                curveToRelative(-0.2f, 14.7f, -12.1f, 26.6f, -26.9f, 26.6f)
                lineToRelative(-82.7f, 0f)
                curveToRelative(-14.8f, 0.1f, -26.9f, -11.8f, -27f, -26.6f)
                lineToRelative(0f, -254.2f)
                curveToRelative(0f, -14.8f, 12f, -26.9f, 26.9f, -26.9f)
                lineToRelative(82.9f, 0f)
                curveToRelative(14.8f, 0f, 26.9f, 12f, 26.9f, 26.9f)
                lineToRelative(0f, 254.2f)
                lineToRelative(-0.1f, 0f)
                close()
                moveToRelative(193.1f, -112f)
                curveToRelative(0f, 14.8f, -12f, 26.9f, -26.9f, 26.9f)
                lineToRelative(-81f, 0f)
                curveToRelative(-14.8f, 0f, -26.9f, -12f, -26.9f, -26.9f)
                lineToRelative(0f, -142.1f)
                curveToRelative(0f, -14.8f, 12f, -26.9f, 26.8f, -26.9f)
                lineToRelative(81.1f, 0f)
                curveToRelative(14.8f, 0f, 26.9f, 12f, 26.9f, 26.9f)
                lineToRelative(0f, 142.1f)
                close()
            }
        }.build()
        return _Trello!!
    }

@Suppress("ObjectPropertyName")
private var _Trello: ImageVector? = null
