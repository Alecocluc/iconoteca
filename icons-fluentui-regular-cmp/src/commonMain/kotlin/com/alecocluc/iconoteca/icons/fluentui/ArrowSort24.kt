package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowSort24: ImageVector
    get() {
        if (_ArrowSort24 != null) {
            return _ArrowSort24!!
        }
        _ArrowSort24 = ImageVector.Builder(
            name = "ArrowSort24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 4f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, 0.75f)
                verticalLineToRelative(12.7f)
                lineToRelative(-3.22f, -3.23f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.14f)
                lineToRelative(4.5f, 4.5f)
                lineToRelative(0.09f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.7f, 0.2f, 0.97f, -0.07f)
                lineToRelative(4.5f, -4.5f)
                lineToRelative(0.07f, -0.09f)
                curveToRelative(0.22f, -0.3f, 0.2f, -0.7f, -0.07f, -0.98f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0.07f)
                lineTo(18f, 17.45f)
                verticalLineTo(4.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.65f)
                close()
                moveToRelative(-11.04f, 0.22f)
                lineToRelative(-4.49f, 4.5f)
                lineToRelative(-0.07f, 0.08f)
                curveToRelative(-0.22f, 0.3f, -0.2f, 0.7f, 0.07f, 0.98f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.3f, 0.22f, 0.71f, 0.2f, 0.98f, -0.07f)
                lineTo(6f, 6.56f)
                verticalLineTo(19.36f)
                curveToRelative(0.05f, 0.36f, 0.37f, 0.64f, 0.75f, 0.64f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                verticalLineTo(6.55f)
                lineToRelative(3.22f, 3.23f)
                lineToRelative(0.08f, 0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.98f, -1.14f)
                lineToRelative(-4.5f, -4.5f)
                lineToRelative(-0.09f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0.07f)
                close()
            }
        }.build()
        return _ArrowSort24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSort24: ImageVector? = null
