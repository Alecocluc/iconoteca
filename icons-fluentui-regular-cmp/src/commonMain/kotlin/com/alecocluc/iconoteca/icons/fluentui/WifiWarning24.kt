package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WifiWarning24: ImageVector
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
                moveToRelative(17.74f, 10.75f)
                lineToRelative(0.3f, 0.3f)
                arcToRelative(2.54f, 2.54f, 0f, false, false, -1.85f, 0.31f)
                arcToRelative(6.56f, 6.56f, 0f, false, false, -10f, 2.12f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.34f, -0.67f)
                arcToRelative(8.06f, 8.06f, 0f, false, true, 12.9f, -2.06f)
                close()
                moveTo(11.96f, 19f)
                lineToRelative(1.21f, -2.43f)
                arcTo(1.5f, 1.5f, 0f, true, false, 11.95f, 19f)
                close()
                moveToRelative(2.23f, -4.46f)
                lineToRelative(0.67f, -1.36f)
                arcToRelative(5.1f, 5.1f, 0f, false, false, -7.48f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.37f, 0.61f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, 5.43f, -1.45f)
                close()
                moveToRelative(6.26f, -6.26f)
                curveToRelative(0.5f, 0.5f, 0.99f, 1.09f, 1.4f, 1.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.23f, 0.85f)
                arcToRelative(10.45f, 10.45f, 0f, false, false, -17.23f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.23f, -0.86f)
                arcToRelative(11.95f, 11.95f, 0f, false, true, 18.29f, -1.69f)
                close()
                moveToRelative(-4.3f, 4.55f)
                lineToRelative(-3.99f, 8f)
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
