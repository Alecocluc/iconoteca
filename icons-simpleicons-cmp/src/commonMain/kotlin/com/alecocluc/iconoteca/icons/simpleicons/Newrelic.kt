package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Newrelic: ImageVector
    get() {
        if (_Newrelic != null) {
            return _Newrelic!!
        }
        _Newrelic = ImageVector.Builder(
            name = "Newrelic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.0015f, 14.3091f)
                verticalLineToRelative(7.384f)
                lineTo(12.0008f, 24f)
                verticalLineTo(12.0008f)
                lineTo(1.6078f, 5.9996f)
                verticalLineToRelative(4.6167f)
                close()
                moveTo(12.0008f, 0f)
                lineTo(2.8232f, 5.2976f)
                lineTo(6.8209f, 7.606f)
                lineToRelative(5.1799f, -2.9893f)
                lineToRelative(6.3936f, 3.6913f)
                verticalLineToRelative(7.384f)
                lineToRelative(-5.1783f, 2.9908f)
                verticalLineToRelative(4.6167f)
                lineToRelative(9.176f, -5.2991f)
                verticalLineTo(5.9996f)
                close()
            }
        }.build()
        return _Newrelic!!
    }

@Suppress("ObjectPropertyName")
private var _Newrelic: ImageVector? = null
