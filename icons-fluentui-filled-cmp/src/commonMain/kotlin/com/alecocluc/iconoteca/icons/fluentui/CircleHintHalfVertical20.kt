package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleHintHalfVertical20: ImageVector
    get() {
        if (_CircleHintHalfVertical20 != null) {
            return _CircleHintHalfVertical20!!
        }
        _CircleHintHalfVertical20 = ImageVector.Builder(
            name = "CircleHintHalfVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, -8f, 8f)
                arcToRelative(8.08f, 8.08f, 0f, false, false, 1.5f, 4.66f)
                arcTo(8.04f, 8.04f, 0f, false, false, 10f, 18f)
                curveToRelative(0.44f, 0f, 0.88f, -0.04f, 1.3f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.24f, -1.49f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, -12.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.24f, -1.47f)
                curveToRelative(-0.42f, -0.07f, -0.86f, -0.1f, -1.3f, -0.1f)
                close()
                moveToRelative(4.66f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.87f, 1.22f)
                curveToRelative(0.57f, 0.41f, 1.08f, 0.92f, 1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.21f, -0.88f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, -1.84f, -1.84f)
                close()
                moveToRelative(3.23f, 5.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.48f, 0.24f)
                curveToRelative(0.12f, 0.69f, 0.12f, 1.43f, 0f, 2.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.48f, 0.24f)
                curveToRelative(0.14f, -0.85f, 0.14f, -1.75f, 0f, -2.6f)
                close()
                moveToRelative(-1.39f, 5.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.22f, -0.87f)
                arcToRelative(6.54f, 6.54f, 0f, false, true, -1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.88f, 1.21f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, 1.84f, -1.84f)
                close()
            }
        }.build()
        return _CircleHintHalfVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHintHalfVertical20: ImageVector? = null
