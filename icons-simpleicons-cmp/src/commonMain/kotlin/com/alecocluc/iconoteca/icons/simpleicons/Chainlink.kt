package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Chainlink: ImageVector
    get() {
        if (_Chainlink != null) {
            return _Chainlink!!
        }
        _Chainlink = ImageVector.Builder(
            name = "Chainlink",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(9.798f, 1.266f)
                lineToRelative(-6f, 3.468f)
                lineTo(1.596f, 6f)
                verticalLineToRelative(12f)
                lineToRelative(2.202f, 1.266f)
                lineToRelative(6.055f, 3.468f)
                lineTo(12.055f, 24f)
                lineToRelative(2.202f, -1.266f)
                lineToRelative(5.945f, -3.468f)
                lineTo(22.404f, 18f)
                verticalLineTo(6f)
                lineToRelative(-2.202f, -1.266f)
                lineToRelative(-6f, -3.468f)
                close()
                moveTo(6f, 15.468f)
                verticalLineTo(8.532f)
                lineToRelative(6f, -3.468f)
                lineToRelative(6f, 3.468f)
                verticalLineToRelative(6.936f)
                lineToRelative(-6f, 3.468f)
                close()
            }
        }.build()
        return _Chainlink!!
    }

@Suppress("ObjectPropertyName")
private var _Chainlink: ImageVector? = null
