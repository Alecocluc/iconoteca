package com.alecocluc.iconoteca.icons.tabler

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Tabler.Filled.PhoneCalling: ImageVector
    get() {
        if (_PhoneCalling != null) {
            return _PhoneCalling!!
        }
        _PhoneCalling = ImageVector.Builder(
            name = "PhoneCalling",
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
                moveTo(16f, 7f)
                verticalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 7f)
                verticalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 7f)
                verticalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
            }
        }.build()
        return _PhoneCalling!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneCalling: ImageVector? = null
