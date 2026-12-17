package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BrainCircuit24: ImageVector
    get() {
        if (_BrainCircuit24 != null) {
            return _BrainCircuit24!!
        }
        _BrainCircuit24 = ImageVector.Builder(
            name = "BrainCircuit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 2f)
                curveToRelative(0.64f, 0f, 1.24f, 0.19f, 1.75f, 0.51f)
                verticalLineToRelative(4.74f)
                horizontalLineToRelative(-1.4f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(1.4f)
                verticalLineToRelative(12.5f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -5.88f, -2.05f)
                arcTo(4f, 4f, 0f, false, true, 2f, 15.25f)
                verticalLineTo(15f)
                curveToRelative(0f, -0.95f, 0.33f, -1.82f, 0.88f, -2.5f)
                horizontalLineTo(6.5f)
                curveToRelative(0.39f, 0f, 0.7f, 0.3f, 0.75f, 0.67f)
                verticalLineTo(13.65f)
                arcToRelative(2f, 2f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-0.4f)
                lineToRelative(-0.01f, -0.23f)
                arcTo(2.25f, 2.25f, 0f, false, false, 6.5f, 11f)
                horizontalLineTo(3.81f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 2.47f, -6.2f)
                arcTo(3.25f, 3.25f, 0f, false, true, 9.5f, 2f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(1.64f, 0f, 3f, 1.22f, 3.22f, 2.8f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 2.08f, 6.63f)
                arcTo(4f, 4f, 0f, false, true, 22f, 15f)
                verticalLineToRelative(0.25f)
                arcToRelative(4f, 4f, 0f, false, true, -3.37f, 3.95f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, -5.88f, 2.05f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(1.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-0.9f)
                arcToRelative(2f, 2f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.9f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-1.75f)
                verticalLineTo(2.51f)
                curveToRelative(0.5f, -0.32f, 1.1f, -0.51f, 1.75f, -0.51f)
                close()
                moveTo(8f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(8f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(8f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _BrainCircuit24!!
    }

@Suppress("ObjectPropertyName")
private var _BrainCircuit24: ImageVector? = null
