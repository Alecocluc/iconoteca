package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AppRegistration: ImageVector
    get() {
        if (_AppRegistration != null) {
            return _AppRegistration!!
        }
        _AppRegistration = ImageVector.Builder(
            name = "AppRegistration",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(4f, 16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(10f, 8.42f)
                verticalLineTo(10f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2.42f)
                close()
                moveToRelative(6.88f, -1.13f)
                lineToRelative(-1.17f, -1.17f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, -0.58f, 0f)
                lineToRelative(-0.88f, 0.88f)
                lineTo(20f, 12.75f)
                lineToRelative(0.88f, -0.88f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, 0f, -0.58f)
                close()
                moveTo(11f, 18.25f)
                verticalLineTo(20f)
                horizontalLineToRelative(1.75f)
                lineToRelative(6.67f, -6.67f)
                lineToRelative(-1.75f, -1.75f)
                close()
                moveTo(16f, 4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _AppRegistration!!
    }

@Suppress("ObjectPropertyName")
private var _AppRegistration: ImageVector? = null
