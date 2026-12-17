package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Protonmail: ImageVector
    get() {
        if (_Protonmail != null) {
            return _Protonmail!!
        }
        _Protonmail = ImageVector.Builder(
            name = "Protonmail",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.24f, 8.998f)
                lineToRelative(3.656f, -3.073f)
                verticalLineToRelative(15.81f)
                horizontalLineTo(2.482f)
                curveTo(1.11f, 21.735f, 0f, 20.609f, 0f, 19.223f)
                verticalLineTo(6.944f)
                lineToRelative(7.58f, 6.38f)
                arcToRelative(2.186f, 2.186f, 0f, false, false, 2.871f, -0.042f)
                lineToRelative(4.792f, -4.284f)
                horizontalLineToRelative(-0.003f)
                close()
                moveToRelative(-5.456f, 3.538f)
                lineToRelative(1.809f, -1.616f)
                arcToRelative(2.438f, 2.438f, 0f, false, true, -1.178f, -0.533f)
                lineTo(0.905f, 2.395f)
                arcTo(0.552f, 0.552f, 0f, false, false, 0f, 2.826f)
                verticalLineToRelative(2.811f)
                lineToRelative(8.226f, 6.923f)
                arcToRelative(1.186f, 1.186f, 0f, false, false, 1.558f, -0.024f)
                close()
                moveTo(23.871f, 2.463f)
                arcToRelative(0.551f, 0.551f, 0f, false, false, -0.776f, -0.068f)
                lineToRelative(-3.199f, 2.688f)
                verticalLineToRelative(16.653f)
                horizontalLineToRelative(1.623f)
                curveToRelative(1.371f, 0f, 2.481f, -1.127f, 2.481f, -2.513f)
                verticalLineTo(2.824f)
                arcToRelative(0.551f, 0.551f, 0f, false, false, -0.129f, -0.36f)
                close()
            }
        }.build()
        return _Protonmail!!
    }

@Suppress("ObjectPropertyName")
private var _Protonmail: ImageVector? = null
