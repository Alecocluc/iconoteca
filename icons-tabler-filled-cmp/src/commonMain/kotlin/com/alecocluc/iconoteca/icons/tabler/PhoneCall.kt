package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.PhoneCall: ImageVector
    get() {
        if (_PhoneCall != null) {
            return _PhoneCall!!
        }
        _PhoneCall = ImageVector.Builder(
            name = "PhoneCall",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.928f, 3.629f)
                lineToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.414f, 1.228f)
                lineToRelative(-1.67f, 1.003f)
                arcToRelative(9.9f, 9.9f, 0f, false, false, 3.296f, 3.297f)
                lineToRelative(1.003f, -1.671f)
                arcToRelative(1f, 1f, 0f, false, true, 1.228f, -0.414f)
                lineToRelative(5f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.629f, 0.928f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.657f, -1.343f, 3f, -3.06f, 2.998f)
                curveToRelative(-8.579f, -0.521f, -15.418f, -7.36f, -15.94f, -15.998f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.928f, 0.629f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
            }
        }.build()
        return _PhoneCall!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneCall: ImageVector? = null
