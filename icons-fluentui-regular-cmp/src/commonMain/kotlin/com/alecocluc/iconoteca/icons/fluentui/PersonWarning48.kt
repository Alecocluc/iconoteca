package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonWarning48: ImageVector
    get() {
        if (_PersonWarning48 != null) {
            return _PersonWarning48!!
        }
        _PersonWarning48 = ImageVector.Builder(
            name = "PersonWarning48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(-7.5f, 10f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -15f, 0f)
                close()
                moveToRelative(-4.25f, 14f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveToRelative(2.47f, 1.5f, 5.64f, 2.33f, 9.1f, 2.56f)
                curveToRelative(-0.08f, -0.8f, 0.06f, -1.66f, 0.46f, -2.46f)
                lineToRelative(0.01f, -0.02f)
                curveToRelative(-3.3f, -0.18f, -6.17f, -0.94f, -8.27f, -2.22f)
                curveToRelative(-2.36f, -1.43f, -3.72f, -3.5f, -3.72f, -6.24f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(15.72f)
                lineToRelative(1.25f, -2.5f)
                horizontalLineTo(12.25f)
                close()
                moveToRelative(31.24f, 18f)
                horizontalLineToRelative(-17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.23f, -3.63f)
                lineToRelative(8.5f, -16.99f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.47f, 0f)
                lineToRelative(8.5f, 17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 43.49f, 46f)
                close()
                moveTo(36f, 31f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(-1f, 11.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _PersonWarning48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning48: ImageVector? = null
