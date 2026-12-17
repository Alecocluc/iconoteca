package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wikiquote: ImageVector
    get() {
        if (_Wikiquote != null) {
            return _Wikiquote!!
        }
        _Wikiquote = ImageVector.Builder(
            name = "Wikiquote",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.152f, 12f)
                arcToRelative(4.037f, 4.037f, 0f, true, true, -8.075f, 0f)
                arcToRelative(4.037f, 4.037f, 0f, false, true, 8.075f, 0f)
                close()
                moveTo(17.292f, 0.822f)
                curveToRelative(-0.286f, -0.287f, -0.581f, -0.56f, -0.885f, -0.822f)
                lineToRelative(-1.528f, 1.527f)
                curveTo(17.872f, 4.036f, 19.778f, 7.8f, 19.778f, 12f)
                reflectiveCurveToRelative(-1.906f, 7.964f, -4.899f, 10.473f)
                lineTo(16.407f, 24f)
                curveToRelative(0.304f, -0.262f, 0.6f, -0.535f, 0.886f, -0.822f)
                arcTo(15.705f, 15.705f, 0f, false, false, 21.923f, 12f)
                curveToRelative(0f, -4.223f, -1.644f, -8.192f, -4.63f, -11.178f)
                close()
                moveTo(13.508f, 2.9f)
                lineTo(12.03f, 4.377f)
                arcToRelative(9.642f, 9.642f, 0f, false, true, 0f, 15.246f)
                lineToRelative(1.477f, 1.477f)
                arcToRelative(11.712f, 11.712f, 0f, false, false, 0f, -18.2f)
                close()
                moveToRelative(-2.735f, 2.735f)
                lineTo(9.349f, 7.057f)
                curveToRelative(1.61f, 1.057f, 2.675f, 2.878f, 2.675f, 4.943f)
                reflectiveCurveToRelative(-1.065f, 3.886f, -2.675f, 4.943f)
                lineToRelative(1.423f, 1.422f)
                arcTo(7.884f, 7.884f, 0f, false, false, 14.005f, 12f)
                arcToRelative(7.884f, 7.884f, 0f, false, false, -3.233f, -6.365f)
                close()
            }
        }.build()
        return _Wikiquote!!
    }

@Suppress("ObjectPropertyName")
private var _Wikiquote: ImageVector? = null
