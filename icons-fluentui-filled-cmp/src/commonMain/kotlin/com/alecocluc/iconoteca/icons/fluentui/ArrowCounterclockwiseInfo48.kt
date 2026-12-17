package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwiseInfo48: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo48 != null) {
            return _ArrowCounterclockwiseInfo48!!
        }
        _ArrowCounterclockwiseInfo48 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(42f, 24.04f)
                curveToRelative(-0.94f, -0.6f, -1.97f, -1.09f, -3.06f, -1.43f)
                arcTo(15f, 15f, 0f, false, false, 13.8f, 13f)
                horizontalLineToRelative(3.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 14.5f)
                verticalLineToRelative(-7f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(3.08f)
                arcTo(18f, 18f, 0f, false, true, 42f, 24f)
                verticalLineToRelative(0.04f)
                close()
                moveTo(24f, 42f)
                horizontalLineToRelative(0.04f)
                curveToRelative(-0.6f, -0.94f, -1.09f, -1.97f, -1.43f, -3.06f)
                arcTo(15f, 15f, 0f, false, true, 9.17f, 21.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.96f, -0.46f)
                arcTo(18f, 18f, 0f, false, false, 24f, 42f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(11f, 11f, 0f, true, true, 22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, -22f, 0f)
                close()
                moveToRelative(10f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(1f, -13.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo48: ImageVector? = null
