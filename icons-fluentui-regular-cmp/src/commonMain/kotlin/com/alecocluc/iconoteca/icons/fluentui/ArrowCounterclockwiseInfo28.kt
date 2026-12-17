package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwiseInfo28: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo28 != null) {
            return _ArrowCounterclockwiseInfo28!!
        }
        _ArrowCounterclockwiseInfo28 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.99f, 14.5f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -1.5f, -0.88f)
                arcTo(9.5f, 9.5f, 0f, false, false, 7.07f, 7.5f)
                horizontalLineToRelative(2.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5f, 8.25f)
                verticalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.7f)
                arcToRelative(11f, 11f, 0f, false, true, 18.49f, 8.54f)
                close()
                moveTo(14f, 25f)
                lineToRelative(0.5f, -0.01f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -0.88f, -1.5f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, -9.05f, -10.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, -0.18f)
                arcTo(11f, 11f, 0f, false, false, 14f, 25f)
                close()
                moveToRelative(0f, -4.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -13f, 0f)
                close()
                moveToRelative(6.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -7.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.25f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo28: ImageVector? = null
