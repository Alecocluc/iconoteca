package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationSettings20: ImageVector
    get() {
        if (_LocationSettings20 != null) {
            return _LocationSettings20!!
        }
        _LocationSettings20 = ImageVector.Builder(
            name = "LocationSettings20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.07f, 11.75f)
                arcToRelative(2f, 2f, 0f, false, false, 2.91f, 0f)
                lineToRelative(0.32f, -0.35f)
                curveToRelative(0.3f, 0.14f, 0.58f, 0.32f, 0.84f, 0.52f)
                lineToRelative(-0.13f, 0.42f)
                arcToRelative(2f, 2f, 0f, false, false, 1.46f, 2.52f)
                lineToRelative(0.35f, 0.09f)
                arcToRelative(4.72f, 4.72f, 0f, false, true, 0f, 1.01f)
                lineToRelative(-0.45f, 0.12f)
                arcToRelative(2f, 2f, 0f, false, false, -1.43f, 2.48f)
                lineToRelative(0.15f, 0.55f)
                curveToRelative(-0.25f, 0.2f, -0.53f, 0.37f, -0.82f, 0.5f)
                lineToRelative(-0.34f, -0.36f)
                arcToRelative(2f, 2f, 0f, false, false, -2.9f, 0f)
                lineToRelative(-0.33f, 0.35f)
                curveToRelative(-0.3f, -0.14f, -0.58f, -0.32f, -0.84f, -0.52f)
                lineToRelative(0.13f, -0.42f)
                arcToRelative(2f, 2f, 0f, false, false, -1.46f, -2.52f)
                lineToRelative(-0.34f, -0.09f)
                arcToRelative(4.72f, 4.72f, 0f, false, true, -0.02f, -1.01f)
                lineToRelative(0.47f, -0.12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.43f, -2.48f)
                lineToRelative(-0.16f, -0.55f)
                curveToRelative(0.25f, -0.2f, 0.53f, -0.37f, 0.82f, -0.5f)
                lineToRelative(0.34f, 0.36f)
                close()
                moveToRelative(-9.02f, -7.7f)
                arcToRelative(7f, 7f, 0f, false, true, 11.85f, 6.13f)
                arcToRelative(5.51f, 5.51f, 0f, false, false, -6.34f, 7.74f)
                arcToRelative(2f, 2f, 0f, false, true, -1.81f, -0.36f)
                lineToRelative(-0.14f, -0.12f)
                lineToRelative(-2.04f, -1.99f)
                lineToRelative(-1.52f, -1.5f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -9.9f)
                close()
                moveTo(15.5f, 14.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-5.5f, -8f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _LocationSettings20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationSettings20: ImageVector? = null
