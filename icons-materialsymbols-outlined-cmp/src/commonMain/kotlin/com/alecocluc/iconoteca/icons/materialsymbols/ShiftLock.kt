package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShiftLock: ImageVector
    get() {
        if (_ShiftLock != null) {
            return _ShiftLock!!
        }
        _ShiftLock = ImageVector.Builder(
            name = "ShiftLock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 740f)
                lineTo(320f, 530f)
                lineTo(120f, 530f)
                lineTo(480f, 80f)
                lineTo(840f, 530f)
                lineTo(640f, 530f)
                lineTo(640f, 740f)
                lineTo(320f, 740f)
                close()
                moveTo(380f, 680f)
                lineTo(580f, 680f)
                lineTo(580f, 470f)
                lineTo(713f, 470f)
                lineTo(480f, 174f)
                lineTo(247f, 470f)
                lineTo(380f, 470f)
                lineTo(380f, 680f)
                close()
                moveTo(480f, 427f)
                close()
                moveTo(140f, 880f)
                lineTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 880f)
                lineTo(140f, 880f)
                close()
            }
        }.build()
        return _ShiftLock!!
    }

@Suppress("ObjectPropertyName")
private var _ShiftLock: ImageVector? = null
