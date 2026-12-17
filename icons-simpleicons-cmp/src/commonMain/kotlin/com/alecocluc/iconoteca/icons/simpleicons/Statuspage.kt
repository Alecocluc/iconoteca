package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Statuspage: ImageVector
    get() {
        if (_Statuspage != null) {
            return _Statuspage!!
        }
        _Statuspage = ImageVector.Builder(
            name = "Statuspage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.008f, 9.597f)
                arcToRelative(5.623f, 5.623f, 0f, true, true, 0f, 11.245f)
                arcToRelative(5.623f, 5.623f, 0f, false, true, 0f, -11.245f)
                close()
                moveTo(0.154f, 8.717f)
                lineToRelative(3.02f, 3.574f)
                arcToRelative(0.639f, 0.639f, 0f, false, false, 0.913f, 0.068f)
                curveToRelative(4.885f, -4.379f, 10.97f, -4.379f, 15.84f, 0f)
                arcToRelative(0.642f, 0.642f, 0f, false, false, 0.916f, -0.068f)
                lineToRelative(3.006f, -3.574f)
                arcToRelative(0.646f, 0.646f, 0f, false, false, -0.075f, -0.906f)
                curveToRelative(-7.1f, -6.204f, -16.462f, -6.204f, -23.555f, 0f)
                arcToRelative(0.65f, 0.65f, 0f, false, false, -0.065f, 0.906f)
                close()
            }
        }.build()
        return _Statuspage!!
    }

@Suppress("ObjectPropertyName")
private var _Statuspage: ImageVector? = null
