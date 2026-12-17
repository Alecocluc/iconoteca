package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.K3s: ImageVector
    get() {
        if (_K3s != null) {
            return _K3s!!
        }
        _K3s = ImageVector.Builder(
            name = "K3s",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.46f, 2.172f)
                horizontalLineTo(2.54f)
                arcTo(2.548f, 2.548f, 0f, false, false, 0f, 4.712f)
                verticalLineToRelative(14.575f)
                arcToRelative(2.548f, 2.548f, 0f, false, false, 2.54f, 2.54f)
                horizontalLineToRelative(18.92f)
                arcToRelative(2.548f, 2.548f, 0f, false, false, 2.54f, -2.54f)
                verticalLineTo(4.713f)
                arcToRelative(2.548f, 2.548f, 0f, false, false, -2.54f, -2.54f)
                close()
                moveTo(10.14f, 16.465f)
                lineTo(5.524f, 19.15f)
                arcToRelative(1.235f, 1.235f, 0f, true, true, -1.242f, -2.137f)
                lineTo(8.9f, 14.33f)
                arcToRelative(1.235f, 1.235f, 0f, true, true, 1.241f, 2.136f)
                close()
                moveToRelative(1.817f, -4.088f)
                horizontalLineToRelative(-0.006f)
                arcToRelative(1.235f, 1.235f, 0f, false, true, -1.23f, -1.24f)
                lineToRelative(0.023f, -5.32f)
                arcToRelative(1.236f, 1.236f, 0f, false, true, 1.236f, -1.23f)
                horizontalLineToRelative(0.005f)
                arcToRelative(1.235f, 1.235f, 0f, false, true, 1.23f, 1.241f)
                lineToRelative(-0.023f, 5.32f)
                arcToRelative(1.236f, 1.236f, 0f, false, true, -1.235f, 1.23f)
                close()
                moveToRelative(8.17f, 6.32f)
                arcToRelative(1.235f, 1.235f, 0f, false, true, -1.688f, 0.453f)
                lineToRelative(-4.624f, -2.67f)
                arcToRelative(1.235f, 1.235f, 0f, true, true, 1.235f, -2.14f)
                lineToRelative(4.624f, 2.67f)
                arcToRelative(1.235f, 1.235f, 0f, false, true, 0.452f, 1.688f)
                close()
            }
        }.build()
        return _K3s!!
    }

@Suppress("ObjectPropertyName")
private var _K3s: ImageVector? = null
