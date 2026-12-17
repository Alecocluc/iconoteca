package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zcash: ImageVector
    get() {
        if (_Zcash != null) {
            return _Zcash!!
        }
        _Zcash = ImageVector.Builder(
            name = "Zcash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12.013f, 12.013f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                close()
                moveToRelative(-1.008f, 4.418f)
                horizontalLineToRelative(2.014f)
                verticalLineToRelative(2.014f)
                lineToRelative(3.275f, -0.002f)
                verticalLineToRelative(1.826f)
                lineToRelative(-5.08f, 6.889f)
                horizontalLineToRelative(5.08f)
                verticalLineToRelative(2.423f)
                horizontalLineToRelative(-3.275f)
                verticalLineToRelative(2.006f)
                horizontalLineToRelative(-2.012f)
                verticalLineToRelative(-2.006f)
                horizontalLineTo(7.72f)
                verticalLineToRelative(-1.826f)
                lineToRelative(5.074f, -6.888f)
                horizontalLineTo(7.719f)
                verticalLineTo(6.432f)
                horizontalLineToRelative(3.273f)
                verticalLineTo(4.418f)
                close()
            }
        }.build()
        return _Zcash!!
    }

@Suppress("ObjectPropertyName")
private var _Zcash: ImageVector? = null
