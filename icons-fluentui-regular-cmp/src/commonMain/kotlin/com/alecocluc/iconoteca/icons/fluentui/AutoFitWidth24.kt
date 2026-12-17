package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AutoFitWidth24: ImageVector
    get() {
        if (_AutoFitWidth24 != null) {
            return _AutoFitWidth24!!
        }
        _AutoFitWidth24 = ImageVector.Builder(
            name = "AutoFitWidth24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 18.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(12.5f)
                close()
                moveToRelative(16.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(12.5f)
                close()
                moveToRelative(-5.35f, -4.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.13f, 0.98f)
                lineToRelative(2.37f, -2.37f)
                curveToRelative(0.2f, -0.12f, 0.35f, -0.37f, 0.35f, -0.66f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -0.35f, -0.66f)
                lineToRelative(-2.37f, -2.37f)
                lineToRelative(-0.08f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0.07f)
                lineToRelative(-0.07f, 0.08f)
                curveToRelative(-0.22f, 0.3f, -0.2f, 0.71f, 0.07f, 0.98f)
                lineToRelative(1.22f, 1.22f)
                horizontalLineTo(8.56f)
                lineToRelative(1.22f, -1.22f)
                lineToRelative(0.08f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -0.88f)
                lineToRelative(-0.08f, -0.08f)
                lineToRelative(-0.1f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.88f, 0f)
                lineToRelative(-0.08f, 0.08f)
                lineToRelative(-2.37f, 2.37f)
                lineToRelative(-0.07f, 0.05f)
                arcTo(0.79f, 0.79f, 0f, false, false, 6f, 12f)
                curveToRelative(0f, 0.29f, 0.14f, 0.54f, 0.35f, 0.66f)
                lineToRelative(2.37f, 2.37f)
                lineToRelative(0.08f, 0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.05f, -1.04f)
                lineToRelative(-0.07f, -0.09f)
                lineToRelative(-1.22f, -1.22f)
                horizontalLineTo(15.44f)
                lineToRelative(-1.22f, 1.22f)
                lineToRelative(-0.07f, 0.08f)
                close()
            }
        }.build()
        return _AutoFitWidth24!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitWidth24: ImageVector? = null
