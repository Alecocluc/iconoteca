package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonProhibited32: ImageVector
    get() {
        if (_PersonProhibited32 != null) {
            return _PersonProhibited32!!
        }
        _PersonProhibited32 = ImageVector.Builder(
            name = "PersonProhibited32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(-8.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 14f, 30f)
                arcToRelative(18f, 18f, 0f, false, false, 3.04f, -0.26f)
                arcTo(8.98f, 8.98f, 0f, false, true, 15.52f, 18f)
                horizontalLineTo(5.5f)
                close()
                moveTo(23f, 30.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -3.12f, -0.97f)
                lineToRelative(7.65f, -7.65f)
                arcTo(5.5f, 5.5f, 0f, false, true, 23f, 28.5f)
                close()
                moveToRelative(3.12f, -10.03f)
                lineToRelative(-7.65f, 7.65f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.65f, -7.65f)
                close()
            }
        }.build()
        return _PersonProhibited32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonProhibited32: ImageVector? = null
