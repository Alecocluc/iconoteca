package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Runkit: ImageVector
    get() {
        if (_Runkit != null) {
            return _Runkit!!
        }
        _Runkit = ImageVector.Builder(
            name = "Runkit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.97f, 14.797f)
                arcToRelative(3f, 3f, 0f, false, true, -1.47f, 3.02f)
                lineToRelative(-9f, 5.2f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 0f)
                lineToRelative(-9f, -5.2f)
                arcToRelative(3f, 3f, 0f, false, true, -1.47f, -3.02f)
                lineToRelative(1.32f, -7.2f)
                arcToRelative(3f, 3f, 0f, false, true, 0.98f, -1.82f)
                arcToRelative(2.96f, 2.96f, 0f, false, true, 0.49f, -0.35f)
                lineToRelative(7.55f, -4.37f)
                arcToRelative(3.01f, 3.01f, 0f, false, true, 3.28f, 0.02f)
                lineToRelative(7.53f, 4.35f)
                curveToRelative(0.1f, 0.05f, 0.19f, 0.1f, 0.28f, 0.17f)
                arcToRelative(3f, 3f, 0f, false, true, 1.19f, 2f)
                close()
                moveToRelative(-9.54f, -10.77f)
                lineToRelative(-7.72f, 1.59f)
                curveToRelative(-0.43f, 0.08f, -0.51f, 0.64f, -0.14f, 0.86f)
                lineToRelative(5.6f, 3.23f)
                curveToRelative(0.23f, 0.13f, 0.5f, 0.07f, 0.63f, -0.19f)
                lineToRelative(1.58f, -3.6f)
                lineToRelative(0.53f, -1.22f)
                curveToRelative(0.16f, -0.35f, -0.11f, -0.75f, -0.5f, -0.67f)
                close()
            }
        }.build()
        return _Runkit!!
    }

@Suppress("ObjectPropertyName")
private var _Runkit: ImageVector? = null
