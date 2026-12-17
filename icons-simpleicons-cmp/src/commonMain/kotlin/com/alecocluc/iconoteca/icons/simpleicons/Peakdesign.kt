package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Peakdesign: ImageVector
    get() {
        if (_Peakdesign != null) {
            return _Peakdesign!!
        }
        _Peakdesign = ImageVector.Builder(
            name = "Peakdesign",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24f, 10.523f)
                lineToRelative(-9.446f, 6.493f)
                lineToRelative(-4.74f, -3.271f)
                lineToRelative(4.723f, -3.255f)
                lineToRelative(3.738f, 2.57f)
                lineToRelative(3.705f, -2.537f)
                close()
                moveToRelative(-6.743f, 3.255f)
                lineToRelative(-2.72f, -1.886f)
                lineToRelative(-2.704f, 1.853f)
                lineToRelative(2.737f, 1.869f)
                close()
                moveToRelative(-7.794f, -0.284f)
                lineToRelative(-3.738f, -2.57f)
                lineToRelative(-3.706f, 2.554f)
                horizontalLineToRelative(-2.019f)
                lineToRelative(9.43f, -6.493f)
                lineToRelative(4.756f, 3.255f)
                close()
                moveToRelative(-2.737f, -3.254f)
                lineToRelative(2.737f, 1.869f)
                lineToRelative(2.704f, -1.869f)
                lineToRelative(-2.737f, -1.87f)
                close()
            }
        }.build()
        return _Peakdesign!!
    }

@Suppress("ObjectPropertyName")
private var _Peakdesign: ImageVector? = null
