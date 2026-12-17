package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSyncCircle28: ImageVector
    get() {
        if (_ArrowSyncCircle28 != null) {
            return _ArrowSyncCircle28!!
        }
        _ArrowSyncCircle28 = ImageVector.Builder(
            name = "ArrowSyncCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(7f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.85f)
                arcToRelative(6f, 6f, 0f, false, false, -10.6f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.27f, 0.79f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 8.07f, 0.86f)
                horizontalLineToRelative(-1.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                close()
                moveTo(7.75f, 19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 8.08f, 0.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.28f, 0.79f)
                arcTo(6f, 6f, 0f, false, true, 8.5f, 16.4f)
                verticalLineToRelative(1.85f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowSyncCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCircle28: ImageVector? = null
