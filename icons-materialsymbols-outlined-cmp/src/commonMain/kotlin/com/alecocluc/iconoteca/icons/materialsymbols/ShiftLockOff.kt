package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShiftLockOff: ImageVector
    get() {
        if (_ShiftLockOff != null) {
            return _ShiftLockOff!!
        }
        _ShiftLockOff = ImageVector.Builder(
            name = "ShiftLockOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                lineTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(320f, 740f)
                lineTo(320f, 530f)
                lineTo(120f, 530f)
                lineTo(302f, 302f)
                lineTo(345f, 345f)
                lineTo(247f, 470f)
                lineTo(380f, 470f)
                lineTo(380f, 680f)
                lineTo(580f, 680f)
                lineTo(580f, 580f)
                lineTo(640f, 640f)
                lineTo(640f, 740f)
                lineTo(320f, 740f)
                close()
                moveTo(615f, 530f)
                lineTo(555f, 470f)
                lineTo(713f, 470f)
                lineTo(480f, 174f)
                lineTo(383f, 298f)
                lineTo(340f, 255f)
                lineTo(480f, 80f)
                lineTo(840f, 530f)
                lineTo(615f, 530f)
                close()
                moveTo(833f, 919f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(469f, 384f)
                close()
                moveTo(427f, 513f)
                close()
            }
        }.build()
        return _ShiftLockOff!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftLockOff: ImageVector? = null
