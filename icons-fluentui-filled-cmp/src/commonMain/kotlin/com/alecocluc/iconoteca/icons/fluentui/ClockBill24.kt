package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockBill24: ImageVector
    get() {
        if (_ClockBill24 != null) {
            return _ClockBill24!!
        }
        _ClockBill24 = ImageVector.Builder(
            name = "ClockBill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 12.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(13f, 1f)
                arcTo(10f, 10f, 0f, false, false, 3f, 11f)
                verticalLineToRelative(0.04f)
                curveToRelative(0.16f, -0.03f, 0.33f, -0.04f, 0.5f, -0.04f)
                horizontalLineToRelative(4f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(6f)
                lineToRelative(-0.01f, 0.3f)
                arcTo(10f, 10f, 0f, true, false, 13f, 1f)
                close()
                moveTo(1f, 14.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 12f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 23f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 20.5f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(6.5f, -0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
            }
        }.build()
        return _ClockBill24!!
    }

@Suppress("ObjectPropertyName")
private var _ClockBill24: ImageVector? = null
