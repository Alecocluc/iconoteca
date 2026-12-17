package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Drizzle: ImageVector
    get() {
        if (_Drizzle != null) {
            return _Drizzle!!
        }
        _Drizzle = ImageVector.Builder(
            name = "Drizzle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.353f, 11.823f)
                arcToRelative(1.036f, 1.036f, 0f, false, false, -0.395f, -1.422f)
                arcToRelative(1.063f, 1.063f, 0f, false, false, -1.437f, 0.399f)
                lineTo(0.138f, 16.702f)
                arcToRelative(1.035f, 1.035f, 0f, false, false, 0.395f, 1.422f)
                arcToRelative(1.063f, 1.063f, 0f, false, false, 1.437f, -0.398f)
                lineToRelative(3.383f, -5.903f)
                close()
                moveToRelative(11.216f, 0f)
                arcToRelative(1.036f, 1.036f, 0f, false, false, -0.394f, -1.422f)
                arcToRelative(1.064f, 1.064f, 0f, false, false, -1.438f, 0.399f)
                lineToRelative(-3.382f, 5.902f)
                arcToRelative(1.036f, 1.036f, 0f, false, false, 0.394f, 1.422f)
                curveToRelative(0.506f, 0.283f, 1.15f, 0.104f, 1.438f, -0.398f)
                lineToRelative(3.382f, -5.903f)
                close()
                moveToRelative(7.293f, -4.525f)
                arcToRelative(1.036f, 1.036f, 0f, false, false, -0.395f, -1.422f)
                arcToRelative(1.062f, 1.062f, 0f, false, false, -1.437f, 0.399f)
                lineToRelative(-3.383f, 5.902f)
                arcToRelative(1.036f, 1.036f, 0f, false, false, 0.395f, 1.422f)
                arcToRelative(1.063f, 1.063f, 0f, false, false, 1.437f, -0.399f)
                lineToRelative(3.383f, -5.902f)
                close()
                moveToRelative(-11.219f, 0f)
                arcToRelative(1.035f, 1.035f, 0f, false, false, -0.394f, -1.422f)
                arcToRelative(1.064f, 1.064f, 0f, false, false, -1.438f, 0.398f)
                lineToRelative(-3.382f, 5.903f)
                arcToRelative(1.036f, 1.036f, 0f, false, false, 0.394f, 1.422f)
                curveToRelative(0.506f, 0.282f, 1.15f, 0.104f, 1.438f, -0.399f)
                lineToRelative(3.382f, -5.902f)
                close()
            }
        }.build()
        return _Drizzle!!
    }

@Suppress("ObjectPropertyName")
private var _Drizzle: ImageVector? = null
