package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncCircle48: ImageVector
    get() {
        if (_ArrowSyncCircle48 != null) {
            return _ArrowSyncCircle48!!
        }
        _ArrowSyncCircle48 = ImageVector.Builder(
            name = "ArrowSyncCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(11f, 12.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(2.48f)
                arcTo(10f, 10f, 0f, false, false, 16f, 18f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2f, 1.5f)
                arcToRelative(7.49f, 7.49f, 0f, false, true, 13.07f, 2f)
                horizontalLineToRelative(-3.82f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(14.25f, 33f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-3.82f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 13.07f, 2f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2f, 1.5f)
                arcToRelative(9.99f, 9.99f, 0f, false, true, -16.5f, -0.73f)
                verticalLineToRelative(2.48f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                close()
            }
        }.build()
        return _ArrowSyncCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCircle48: ImageVector? = null
