package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlowSparkle20: ImageVector
    get() {
        if (_FlowSparkle20 != null) {
            return _FlowSparkle20!!
        }
        _FlowSparkle20 = ImageVector.Builder(
            name = "FlowSparkle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 4.25f)
                close()
                moveToRelative(3.5f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(9.38f, 7.03f)
                lineToRelative(0.35f, 1.07f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.4f, 1.4f)
                lineToRelative(1.09f, 0.35f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, 0.8f)
                lineToRelative(-1.07f, 0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(-0.35f, 1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, -0.8f, 0f)
                lineToRelative(-0.35f, -1.07f)
                arcToRelative(2.22f, 2.22f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-1.07f, -0.35f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, -0.8f)
                lineToRelative(1.07f, -0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.38f, -1.4f)
                lineToRelative(0.35f, -1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0.8f, 0f)
                close()
                moveTo(13.75f, 5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                horizontalLineToRelative(4.84f)
                arcToRelative(1.45f, 1.45f, 0f, false, true, 0.32f, -1.5f)
                horizontalLineTo(6.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, -3.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _FlowSparkle20!!
    }

@Suppress("ObjectPropertyName")
private var _FlowSparkle20: ImageVector? = null
