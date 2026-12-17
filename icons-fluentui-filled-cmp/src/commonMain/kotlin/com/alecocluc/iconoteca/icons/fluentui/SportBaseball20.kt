package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportBaseball20: ImageVector
    get() {
        if (_SportBaseball20 != null) {
            return _SportBaseball20!!
        }
        _SportBaseball20 = ImageVector.Builder(
            name = "SportBaseball20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                curveToRelative(0f, 1.55f, -0.44f, 3f, -1.2f, 4.22f)
                curveToRelative(-0.95f, -0.7f, -2f, -1.24f, -3.14f, -1.63f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.32f, 0.95f)
                curveToRelative(1.04f, 0.35f, 2f, 0.86f, 2.88f, 1.5f)
                arcToRelative(7.98f, 7.98f, 0f, false, true, -12.44f, 0f)
                curveToRelative(0.87f, -0.64f, 1.84f, -1.15f, 2.88f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.32f, -0.95f)
                curveToRelative(-1.13f, 0.39f, -2.2f, 0.94f, -3.14f, 1.63f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, 0f, -8.43f)
                curveToRelative(0.94f, 0.7f, 2f, 1.25f, 3.14f, 1.63f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.32f, -0.95f)
                arcToRelative(10.47f, 10.47f, 0f, false, true, -2.88f, -1.5f)
                arcToRelative(7.98f, 7.98f, 0f, false, true, 12.44f, 0f)
                curveToRelative(-0.87f, 0.64f, -1.84f, 1.15f, -2.88f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.32f, 0.95f)
                curveToRelative(1.14f, -0.38f, 2.2f, -0.94f, 3.14f, -1.63f)
                arcTo(7.96f, 7.96f, 0f, false, true, 18f, 10f)
                close()
                moveToRelative(-8f, 3f)
                curveToRelative(0.49f, 0f, 0.96f, 0.03f, 1.43f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.14f, -1f)
                arcToRelative(11.6f, 11.6f, 0f, false, false, -3.14f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.14f, 1f)
                curveToRelative(0.47f, -0.07f, 0.94f, -0.1f, 1.43f, -0.1f)
                close()
                moveTo(8.57f, 6.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.99f)
                arcToRelative(11.6f, 11.6f, 0f, false, false, 3.14f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.14f, -1f)
                arcToRelative(10.6f, 10.6f, 0f, false, true, -2.86f, 0f)
                close()
            }
        }.build()
        return _SportBaseball20!!
    }

@Suppress("ObjectPropertyName")
private var _SportBaseball20: ImageVector? = null
