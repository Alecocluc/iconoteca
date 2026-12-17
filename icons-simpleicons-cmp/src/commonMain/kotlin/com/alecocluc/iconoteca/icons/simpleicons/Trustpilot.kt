package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Trustpilot: ImageVector
    get() {
        if (_Trustpilot != null) {
            return _Trustpilot!!
        }
        _Trustpilot = ImageVector.Builder(
            name = "Trustpilot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.227f, 16.67f)
                lineToRelative(2.19f, 6.742f)
                lineToRelative(-7.413f, -5.388f)
                lineToRelative(5.223f, -1.354f)
                close()
                moveTo(24f, 9.31f)
                horizontalLineToRelative(-9.165f)
                lineTo(12.005f, 0.589f)
                lineToRelative(-2.84f, 8.723f)
                lineTo(0f, 9.3f)
                lineToRelative(7.422f, 5.397f)
                lineToRelative(-2.84f, 8.714f)
                lineToRelative(7.422f, -5.388f)
                lineToRelative(4.583f, -3.326f)
                lineTo(24f, 9.311f)
                close()
            }
        }.build()
        return _Trustpilot!!
    }

@Suppress("ObjectPropertyName")
private var _Trustpilot: ImageVector? = null
