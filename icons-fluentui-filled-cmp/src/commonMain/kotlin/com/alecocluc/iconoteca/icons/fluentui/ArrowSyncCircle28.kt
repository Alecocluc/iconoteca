package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSyncCircle28: ImageVector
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
                moveTo(2f, 14f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(19f, -4.25f)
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
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(16.4f)
                arcToRelative(6f, 6f, 0f, false, false, 10.6f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.27f, -0.8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -8.07f, -0.85f)
                horizontalLineToRelative(1.49f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _ArrowSyncCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSyncCircle28: ImageVector? = null
