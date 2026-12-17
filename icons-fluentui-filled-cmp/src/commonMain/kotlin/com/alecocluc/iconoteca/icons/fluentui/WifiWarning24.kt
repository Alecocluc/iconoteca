package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WifiWarning24: ImageVector
    get() {
        if (_WifiWarning24 != null) {
            return _WifiWarning24!!
        }
        _WifiWarning24 = ImageVector.Builder(
            name = "WifiWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.78f, 10.7f)
                lineToRelative(0.35f, 0.38f)
                curveToRelative(-0.8f, -0.2f, -1.67f, -0.02f, -2.3f, 0.56f)
                arcToRelative(6.13f, 6.13f, 0f, false, false, -9.26f, 2.04f)
                arcToRelative(1f, 1f, 0f, false, true, -1.78f, -0.9f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, 13f, -2.07f)
                close()
                moveTo(11.96f, 19f)
                lineToRelative(1.21f, -2.43f)
                arcTo(1.5f, 1.5f, 0f, true, false, 11.95f, 19f)
                close()
                moveToRelative(2.07f, -4.15f)
                lineToRelative(0.9f, -1.8f)
                arcToRelative(5.23f, 5.23f, 0f, false, false, -7.69f, 2.26f)
                arcToRelative(1f, 1f, 0f, true, false, 1.84f, 0.8f)
                arcToRelative(3.23f, 3.23f, 0f, false, true, 4.95f, -1.26f)
                close()
                moveToRelative(6.39f, -6.55f)
                curveToRelative(0.5f, 0.5f, 0.99f, 1.09f, 1.4f, 1.69f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, 1.14f)
                arcToRelative(9.92f, 9.92f, 0f, false, false, -16.36f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1.64f, -1.15f)
                arcTo(11.92f, 11.92f, 0f, false, true, 20.42f, 8.3f)
                close()
                moveToRelative(-4.26f, 4.53f)
                lineToRelative(-4f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.5f, 23f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.34f, -2.17f)
                lineToRelative(-4f, -8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                close()
                moveTo(18f, 15.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _WifiWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _WifiWarning24: ImageVector? = null
