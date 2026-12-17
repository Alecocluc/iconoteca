package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonProhibited24: ImageVector
    get() {
        if (_PersonProhibited24 != null) {
            return _PersonProhibited24!!
        }
        _PersonProhibited24 = ImageVector.Builder(
            name = "PersonProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-5.48f, 2f)
                curveToRelative(-0.3f, 0.46f, -0.53f, 0.97f, -0.7f, 1.5f)
                horizontalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.9f)
                curveToRelative(0f, 0.66f, 0.29f, 1.29f, 0.79f, 1.71f)
                curveTo(5.55f, 19.95f, 7.44f, 20.5f, 10f, 20.5f)
                curveToRelative(0.6f, 0f, 1.16f, -0.03f, 1.69f, -0.09f)
                curveToRelative(0.25f, 0.5f, 0.56f, 0.96f, 0.93f, 1.38f)
                curveToRelative(-0.8f, 0.14f, -1.68f, 0.21f, -2.62f, 0.21f)
                curveToRelative(-2.89f, 0f, -5.13f, -0.66f, -6.7f, -2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.16f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15.01f, 3.01f, 14f, 4.25f, 14f)
                horizontalLineToRelative(7.77f)
                close()
                moveToRelative(8.79f, 1.25f)
                lineToRelative(-5.56f, 5.56f)
                arcToRelative(4f, 4f, 0f, false, false, 5.56f, -5.56f)
                close()
                moveTo(17.5f, 13.5f)
                arcToRelative(4f, 4f, 0f, false, false, -3.3f, 6.25f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -2.25f, -0.69f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonProhibited24: ImageVector? = null
