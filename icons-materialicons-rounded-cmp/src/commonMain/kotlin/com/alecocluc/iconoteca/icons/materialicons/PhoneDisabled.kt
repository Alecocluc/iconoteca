package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PhoneDisabled: ImageVector
    get() {
        if (_PhoneDisabled != null) {
            return _PhoneDisabled!!
        }
        _PhoneDisabled = ImageVector.Builder(
            name = "PhoneDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.54f, 17.37f)
                arcToRelative(16.868f, 16.868f, 0f, false, true, -9.45f, 3.61f)
                curveToRelative(-1.13f, 0.07f, -2.07f, -0.87f, -2.07f, -2f)
                verticalLineToRelative(-1.73f)
                curveToRelative(-0.01f, -1.01f, 0.75f, -1.86f, 1.76f, -1.98f)
                lineToRelative(2.54f, -0.29f)
                curveToRelative(0.61f, -0.07f, 1.21f, 0.14f, 1.64f, 0.57f)
                lineToRelative(1.84f, 1.84f)
                curveToRelative(0.81f, -0.41f, 1.59f, -0.9f, 2.31f, -1.45f)
                lineTo(2.1f, 4.93f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                curveToRelative(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0f)
                lineTo(20.49f, 20.5f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineToRelative(-4.54f, -4.54f)
                close()
                moveToRelative(2.85f, -6.57f)
                lineToRelative(-1.85f, -1.85f)
                arcToRelative(1.99f, 1.99f, 0f, false, true, -0.57f, -1.64f)
                lineToRelative(0.29f, -2.52f)
                curveToRelative(0.12f, -1.01f, 0.97f, -1.77f, 1.99f, -1.77f)
                horizontalLineToRelative(1.73f)
                curveToRelative(1.13f, 0f, 2.07f, 0.94f, 2f, 2.07f)
                arcToRelative(16.94f, 16.94f, 0f, false, true, -3.62f, 9.47f)
                lineToRelative(-1.43f, -1.43f)
                curveToRelative(0.55f, -0.73f, 1.04f, -1.51f, 1.46f, -2.33f)
                close()
            }
        }.build()
        return _PhoneDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneDisabled: ImageVector? = null
