package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonWarning32: ImageVector
    get() {
        if (_PersonWarning32 != null) {
            return _PersonWarning32!!
        }
        _PersonWarning32 = ImageVector.Builder(
            name = "PersonWarning32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 9f)
                arcTo(7f, 7f, 0f, true, true, 9f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(7.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcToRelative(15f, 15f, 0f, false, false, 6.63f, 2.12f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, -0.25f, -2.04f)
                curveToRelative(-2.08f, -0.25f, -3.91f, -0.89f, -5.3f, -1.77f)
                curveTo(6.94f, 24.95f, 6f, 23.47f, 6f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(10.55f)
                lineToRelative(1.07f, -2f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(14.24f, -1.74f)
                lineToRelative(-6f, 11.3f)
                arcToRelative(2f, 2f, 0f, false, false, 1.76f, 2.94f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 1.76f, -2.94f)
                lineToRelative(-6f, -11.3f)
                arcToRelative(1.43f, 1.43f, 0f, false, false, -2.52f, 0f)
                close()
                moveToRelative(2f, 3.49f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                close()
                moveTo(24f, 28f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _PersonWarning32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning32: ImageVector? = null
