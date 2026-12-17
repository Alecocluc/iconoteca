package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyReset24: ImageVector
    get() {
        if (_KeyReset24 != null) {
            return _KeyReset24!!
        }
        _KeyReset24 = ImageVector.Builder(
            name = "KeyReset24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 2.05f)
                arcTo(6.55f, 6.55f, 0f, false, false, 9.06f, 9.7f)
                curveToRelative(0.02f, 0.1f, -0.02f, 0.2f, -0.07f, 0.25f)
                lineToRelative(-6.24f, 6.23f)
                curveToRelative(-0.51f, 0.52f, -0.8f, 1.22f, -0.8f, 1.95f)
                verticalLineToRelative(2.17f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-1.25f)
                horizontalLineTo(9.7f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-1.75f)
                horizontalLineToRelative(0.33f)
                curveToRelative(0.1f, -0.16f, 0.23f, -0.3f, 0.38f, -0.42f)
                lineTo(10f, 14f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -2.48f)
                lineToRelative(2f, -2f)
                arcTo(1.75f, 1.75f, 0f, false, true, 14.98f, 11f)
                horizontalLineTo(17f)
                arcToRelative(6f, 6f, 0f, false, true, 3.8f, 1.35f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -5.3f, -10.3f)
                close()
                moveToRelative(1.5f, 3.7f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(-3.22f, 5.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(2f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.72f, -0.72f)
                horizontalLineTo(17f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, 5f, -5f)
                horizontalLineToRelative(-3.94f)
                lineToRelative(0.72f, -0.72f)
                close()
            }
        }.build()
        return _KeyReset24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyReset24: ImageVector? = null
