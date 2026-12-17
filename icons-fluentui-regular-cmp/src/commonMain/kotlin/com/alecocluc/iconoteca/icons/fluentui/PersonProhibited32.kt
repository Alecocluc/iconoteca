package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonProhibited32: ImageVector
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
                moveTo(21f, 9f)
                arcTo(7f, 7f, 0f, true, true, 7f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcTo(5f, 5f, 0f, true, false, 9f, 9f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(5.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 14f, 30f)
                arcToRelative(18f, 18f, 0f, false, false, 3.04f, -0.26f)
                arcToRelative(9.05f, 9.05f, 0f, false, true, -1.57f, -1.8f)
                curveToRelative(-0.48f, 0.04f, -0.97f, 0.06f, -1.47f, 0.06f)
                curveToRelative(-2.88f, 0f, -5.43f, -0.74f, -7.24f, -1.9f)
                curveTo(4.94f, 24.96f, 4f, 23.48f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(9.01f)
                curveToRelative(0.25f, -0.71f, 0.6f, -1.38f, 1f, -2f)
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
