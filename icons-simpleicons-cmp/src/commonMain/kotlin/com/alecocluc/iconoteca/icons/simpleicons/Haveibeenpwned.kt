package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Haveibeenpwned: ImageVector
    get() {
        if (_Haveibeenpwned != null) {
            return _Haveibeenpwned!!
        }
        _Haveibeenpwned = ImageVector.Builder(
            name = "Haveibeenpwned",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.89f, 3.872f)
                lineTo(0f, 13.598f)
                horizontalLineToRelative(4.7f)
                lineToRelative(1.889f, -9.726f)
                close()
                moveTo(7.171f, 8.56f)
                lineToRelative(-0.98f, 5.038f)
                horizontalLineToRelative(4.7f)
                lineToRelative(0.98f, -5.038f)
                close()
                moveToRelative(5.936f, 1.306f)
                lineToRelative(-0.723f, 3.732f)
                horizontalLineToRelative(4.7f)
                lineToRelative(0.722f, -3.732f)
                close()
                moveToRelative(6.192f, 0f)
                lineToRelative(-0.723f, 3.732f)
                horizontalLineToRelative(4.7f)
                lineTo(24f, 9.866f)
                close()
                moveTo(5.912f, 15.09f)
                lineToRelative(-0.979f, 5.038f)
                horizontalLineToRelative(4.7f)
                lineToRelative(0.98f, -5.038f)
                close()
            }
        }.build()
        return _Haveibeenpwned!!
    }

@Suppress("ObjectPropertyName")
private var _Haveibeenpwned: ImageVector? = null
