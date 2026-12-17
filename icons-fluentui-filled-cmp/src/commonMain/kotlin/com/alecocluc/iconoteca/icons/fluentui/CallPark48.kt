package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallPark48: ImageVector
    get() {
        if (_CallPark48 != null) {
            return _CallPark48!!
        }
        _CallPark48 = ImageVector.Builder(
            name = "CallPark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.54f, 12.49f)
                curveTo(4.38f, 7.13f, 9.08f, 3.75f, 14f, 3.75f)
                horizontalLineToRelative(0.15f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 4.96f, 3.52f)
                lineToRelative(1.57f, 4.48f)
                curveToRelative(0.77f, 2.2f, 0f, 4.65f, -1.9f, 6.01f)
                lineToRelative(-2.77f, 1.98f)
                curveToRelative(-0.81f, 0.58f, -1.02f, 1.34f, -0.8f, 1.9f)
                curveToRelative(1.01f, 2.45f, 3.3f, 5.76f, 5.17f, 7.68f)
                curveToRelative(0.45f, 0.46f, 1.22f, 0.62f, 2.07f, 0.31f)
                lineToRelative(2.95f, -1.08f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 5.86f, 1.58f)
                lineToRelative(2.41f, 2.92f)
                curveToRelative(1.4f, 1.7f, 1.58f, 4.1f, 0.43f, 5.99f)
                curveToRelative(-2.64f, 4.31f, -8.15f, 6.45f, -12.64f, 3.37f)
                arcTo(39.98f, 39.98f, 0f, false, true, 9.42f, 29.38f)
                arcToRelative(35.8f, 35.8f, 0f, false, true, -4.88f, -16.9f)
                close()
                moveTo(29.25f, 4f)
                curveTo(28.56f, 4f, 28f, 4.56f, 28f, 5.25f)
                verticalLineToRelative(17.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(5.25f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 0f, -12.5f)
                horizontalLineToRelative(-6.5f)
                close()
                moveToRelative(6.5f, 10f)
                horizontalLineTo(30.5f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(5.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 7.5f)
                close()
            }
        }.build()
        return _CallPark48!!
    }

@Suppress("ObjectPropertyName")
private var _CallPark48: ImageVector? = null
