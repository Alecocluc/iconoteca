package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallMissed24: ImageVector
    get() {
        if (_CallMissed24 != null) {
            return _CallMissed24!!
        }
        _CallMissed24 = ImageVector.Builder(
            name = "CallMissed24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.93f, 5.66f)
                curveToRelative(-1.96f, -1.73f, -5.02f, -2.6f, -9.18f, -2.59f)
                curveToRelative(-4.16f, 0f, -7.13f, 0.88f, -8.9f, 2.6f)
                arcToRelative(2.82f, 2.82f, 0f, false, false, -0.73f, 2.86f)
                lineToRelative(0.31f, 1.03f)
                arcToRelative(2.17f, 2.17f, 0f, false, false, 2.28f, 1.51f)
                lineToRelative(2.03f, -0.2f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.71f, -1.55f)
                lineToRelative(0.4f, -2.2f)
                arcToRelative(8.1f, 8.1f, 0f, false, true, 6.22f, -0.18f)
                lineToRelative(0.64f, 2.35f)
                curveToRelative(0.22f, 0.85f, 0.98f, 1.48f, 1.87f, 1.57f)
                lineToRelative(2.05f, 0.2f)
                curveToRelative(1.03f, 0.1f, 1.94f, -0.56f, 2.12f, -1.53f)
                lineToRelative(0.2f, -1.04f)
                curveToRelative(0.2f, -1.02f, -0.2f, -2.1f, -1.02f, -2.83f)
                close()
                moveTo(11.75f, 14f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.75f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(0.25f, -3f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(-4f, 5.5f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
            }
        }.build()
        return _CallMissed24!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissed24: ImageVector? = null
