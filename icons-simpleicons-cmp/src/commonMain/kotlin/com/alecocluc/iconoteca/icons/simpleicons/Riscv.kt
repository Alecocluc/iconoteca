package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Riscv: ImageVector
    get() {
        if (_Riscv != null) {
            return _Riscv!!
        }
        _Riscv = ImageVector.Builder(
            name = "Riscv",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.94945f, 0.05132f)
                horizontalLineToRelative(16.9479f)
                verticalLineToRelative(6.2099f)
                lineToRelative(-10.42482f, 14.7424f)
                lineToRelative(-0.52374f, 0.73429f)
                lineToRelative(-5.7888f, -6.84154f)
                curveToRelative(4.10309f, -0.73955f, 6.2099f, -3.89648f, 6.2099f, -7.37054f)
                curveToRelative(0f, -3.47539f, -2.10681f, -7.0534f, -6.42044f, -7.4745f)
                close()
                moveTo(1.47516f, 13.42121f)
                lineToRelative(8.73912f, 10.52747f)
                horizontalLineTo(0f)
                verticalLineTo(3.4188f)
                horizontalLineToRelative(5.47428f)
                curveToRelative(2.94506f, 0f, 4.42154f, 1.9989f, 4.42154f, 4.10703f)
                curveToRelative(0f, 2.1068f, -1.47648f, 4.20967f, -4.42154f, 4.20967f)
                horizontalLineTo(1.47516f)
                verticalLineToRelative(1.6857f)
                close()
                moveToRelative(14.0693f, 10.52747f)
                horizontalLineTo(24f)
                verticalLineTo(12.1566f)
                lineToRelative(-7.68505f, 10.73802f)
                lineToRelative(-0.77048f, 1.05406f)
                close()
            }
        }.build()
        return _Riscv!!
    }

@Suppress("ObjectPropertyName")
private var _Riscv: ImageVector? = null
