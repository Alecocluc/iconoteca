package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleShadow24: ImageVector
    get() {
        if (_CircleShadow24 != null) {
            return _CircleShadow24!!
        }
        _CircleShadow24 = ImageVector.Builder(
            name = "CircleShadow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.44f, 20.38f)
                lineToRelative(-3.16f, -3.16f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.2f, 2.2f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -2.4f, -0.51f)
                lineToRelative(-2.49f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.05f, -0.01f)
                arcTo(8.5f, 8.5f, 0f, false, true, 17.45f, 5.49f)
                curveToRelative(-0.27f, 0.29f, -0.27f, 0.75f, 0.02f, 1.04f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.28f, 0.75f, 0.45f, 1.55f, 0.51f, 2.39f)
                lineToRelative(-2.2f, -2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(3.16f, 3.16f)
                curveToRelative(-0.09f, 0.5f, -0.22f, 1f, -0.4f, 1.48f)
                lineToRelative(-2.7f, -2.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(3.08f, 3.08f)
                curveToRelative(-0.23f, 0.38f, -0.5f, 0.75f, -0.78f, 1.1f)
                lineToRelative(-2.74f, -2.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.74f, 2.74f)
                curveToRelative(-0.35f, 0.28f, -0.71f, 0.55f, -1.1f, 0.78f)
                lineToRelative(-3.08f, -3.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.7f, 2.7f)
                curveToRelative(-0.47f, 0.18f, -0.97f, 0.31f, -1.48f, 0.4f)
                close()
                moveTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, -20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, 20f)
                close()
            }
        }.build()
        return _CircleShadow24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleShadow24: ImageVector? = null
