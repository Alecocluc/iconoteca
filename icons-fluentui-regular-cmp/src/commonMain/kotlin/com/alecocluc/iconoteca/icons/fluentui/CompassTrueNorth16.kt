package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CompassTrueNorth16: ImageVector
    get() {
        if (_CompassTrueNorth16 != null) {
            return _CompassTrueNorth16!!
        }
        _CompassTrueNorth16 = ImageVector.Builder(
            name = "CompassTrueNorth16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(-0.92f, 2.12f)
                arcToRelative(1f, 1f, 0f, false, true, 1.85f, 0f)
                lineToRelative(1.05f, 2.53f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 2.7f)
                lineToRelative(-1.05f, 2.53f)
                arcToRelative(1f, 1f, 0f, false, true, -1.85f, 0f)
                lineTo(6.02f, 9.35f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -2.7f)
                lineToRelative(1.06f, -2.53f)
                close()
                moveTo(9.15f, 8.7f)
                curveToRelative(-0.13f, 0.08f, -0.28f, 0.15f, -0.45f, 0.2f)
                curveToRelative(-0.46f, 0.13f, -0.94f, 0.13f, -1.4f, 0f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -0.45f, -0.2f)
                lineToRelative(0.1f, 0.26f)
                lineTo(8f, 11.5f)
                lineToRelative(1.06f, -2.54f)
                lineToRelative(0.1f, -0.26f)
                close()
                moveTo(7.04f, 6.8f)
                curveToRelative(-0.2f, 0.47f, 0.06f, 1f, 0.54f, 1.14f)
                curveToRelative(0.28f, 0.08f, 0.57f, 0.08f, 0.84f, 0f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, 0.54f, -1.13f)
                lineTo(8f, 4.5f)
                lineToRelative(-0.96f, 2.3f)
                close()
            }
        }.build()
        return _CompassTrueNorth16!!
    }

@Suppress("ObjectPropertyName")
private var _CompassTrueNorth16: ImageVector? = null
