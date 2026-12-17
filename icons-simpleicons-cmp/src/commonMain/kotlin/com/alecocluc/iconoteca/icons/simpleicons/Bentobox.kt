package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bentobox: ImageVector
    get() {
        if (_Bentobox != null) {
            return _Bentobox!!
        }
        _Bentobox = ImageVector.Builder(
            name = "Bentobox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.406f, 3.821f)
                lineToRelative(2.723f, -2.725f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 5.29f, 0f)
                lineToRelative(0.078f, 0.078f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 0f, 5.29f)
                lineToRelative(-2.723f, 2.723f)
                lineToRelative(-5.368f, -5.366f)
                close()
                moveToRelative(7.407f, 7.407f)
                lineToRelative(2.723f, -2.723f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 5.29f, 0f)
                lineToRelative(0.078f, 0.078f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 0f, 5.29f)
                lineToRelative(-2.725f, 2.723f)
                lineToRelative(-5.369f, -5.368f)
                horizontalLineToRelative(0.003f)
                close()
                moveTo(0f, 11.228f)
                lineToRelative(2.723f, -2.723f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 5.29f, 0f)
                lineToRelative(0.079f, 0.078f)
                arcToRelative(3.742f, 3.742f, 0f, false, true, 0f, 5.29f)
                lineToRelative(-2.724f, 2.723f)
                lineTo(0f, 11.228f)
                close()
                moveToRelative(7.406f, 7.406f)
                lineToRelative(2.723f, -2.723f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 5.29f, 0f)
                lineToRelative(0.078f, 0.078f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 0f, 5.29f)
                lineTo(12.774f, 24f)
                lineToRelative(-5.368f, -5.366f)
                close()
            }
        }.build()
        return _Bentobox!!
    }

@Suppress("ObjectPropertyName")
private var _Bentobox: ImageVector? = null
